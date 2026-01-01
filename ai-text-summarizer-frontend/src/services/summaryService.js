import axios from "axios";

const API_URL = "http://localhost:8080/api/summaries";

export const summarizeText = async (text) => {
  const response = await axios.post(API_URL, {
    text: text,
  });
  return response.data;
};
