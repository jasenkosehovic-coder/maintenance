export interface LoginDataResponse {
  authenticationToken: string;
  refreshToken: string;
  expiresAt: string | Date | number;
  username: string;
  companyId: number;
  companyName: string;
  firstName: string;
  lastName: string;
  roles: string[];
  userMessageList: UserMessageDTO[];
}

export interface UserMessageDTO {
  messageCode: string;
  messageText: string;
}
