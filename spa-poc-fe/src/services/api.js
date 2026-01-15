const API_BASE_URL = 'http://localhost:8080';

export const fetchGridRecords = async () => {
  try {
    const response = await fetch(`${API_BASE_URL}/grid`);
    if (!response.ok) {
      throw new Error('Failed to fetch grid records');
    }
    return await response.json();
  } catch (error) {
    console.error('Error fetching grid records:', error);
    throw error;
  }
};

export const createGridRecord = async (record) => {
  try {
    const response = await fetch(`${API_BASE_URL}/grid`, {
      method: 'POST',
      headers: {
        'Content-Type': 'application/json',
      },
      body: JSON.stringify(record),
    });
    if (!response.ok) {
      const errorText = await response.text();
      throw new Error(errorText || 'Failed to create grid record');
    }
    return response;
  } catch (error) {
    console.error('Error creating grid record:', error);
    throw error;
  }
};
