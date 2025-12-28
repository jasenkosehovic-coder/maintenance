export interface LoginResponse {
    authenticationToken: string;
    refreshToken: string;
    expiresAt: string | Date | number;
    username: string;
    roles: string[];
}
