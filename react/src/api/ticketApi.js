const API_BASE_URL = import.meta.env.VITE_API_BASE_URL;

if (!API_BASE_URL) {
  throw new Error("VITE_API_BASE_URL is not configured");
}

async function request(path, options = {}) {
  const response = await fetch(`${API_BASE_URL}${path}`, {
    credentials: "omit",
    ...options,
  });

  if (!response.ok) {
    const problem = await response.json().catch(() => null);

    const correlationId =
      response.headers.get("X-Correlation-ID") || problem?.correlationId;

    const meesage =
      problem?.detail || problem?.title || `HTTP Error ${response.status}`;

    const reference = correlationId ? `| Reference: ${correlationId}` : "";

    throw new Error(`${meesage} : ${reference}`);
  }

  return response;
}

export async function getTickets(afterId = 0, size = 10) {
  const params = new URLSearchParams({
    afterId: String(afterId),
    size: String(size),
  });

  const response = await request(`/tickets?${params.toString()}`);

  return response.json();
}

export async function createTicket(ticket) {
  const response = await request("/tickets", {
    method: "POST",
    headers: {
      "Content-Type": "application/json",
    },
    body: JSON.stringify(ticket),
  });

  return {
    data: await response.json(),
    location: response.headers.get("Location"),
  };
}

export async function uploadAttachment(ticketId, file) {
  const formData = new FormData();
  formData.append("file", file);

  const response = await request(
    `/tickets/${encodeURIComponent(ticketId)}/attachments`,
    {
      method: "POST",
      body: formData,
    },
  );

  return response.json();
}

export async function downloadAttachment(ticketId, fileId) {
  const response = await request(
    `/tickets/${encodeURIComponent(ticketId)}` +
      `/attachments/${encodeURIComponent(fileId)}/download`,
  );

  const disposition = response.headers.get("Content-Disposition");

  const blob = await response.blob();

  return {
    blob,
    disposition,
  };
}
