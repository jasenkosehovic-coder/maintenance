export interface LoginDataResponse {
  authenticationToken: string;
  refreshToken: string;
  expiresAt: string | Date | number;
  username: string;
  userId: number;
  companyId: number;
  companyName: string;
  firstName: string;
  lastName: string;
  mail: string;
  oib: string;
  picture: string | null;
  pictureType: string | null;
  licenceDate: string | Date | number | null;
  roles: string[];
  userMessageList: UserMessageDTO[];
}

export interface UserMessageDTO {
  messageCode: string;
  messageText: string;
}
