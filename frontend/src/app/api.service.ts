import { Injectable } from "@angular/core";
import { HttpClient } from "@angular/common/http";
import { Observable } from "rxjs";

export interface Beneficiary {
  id?: string;
  nom: string;
  prenom: string;
  rib: string;
  type: "PHYSIQUE" | "MORALE";
}

export interface Transfer {
  id?: string;
  beneficiaryId: string;
  sourceRib: string;
  amount: number;
  description: string;
  type: "NORMAL" | "INSTANTANE";
  status?: string;
  date?: string;
}

@Injectable({ providedIn: "root" })
export class ApiService {
  private readonly beneficiaryBase = "/beneficiary-service";
  private readonly transferBase = "/transfer-service";
  private readonly chatBase = "/chat-bot-service";

  constructor(private http: HttpClient) {}

  getBeneficiaries(): Observable<Beneficiary[]> {
    return this.http.get<Beneficiary[]>(`${this.beneficiaryBase}/queries/beneficiaries`);
  }

  createBeneficiary(payload: Beneficiary): Observable<{ beneficiaryId: string }> {
    return this.http.post<{ beneficiaryId: string }>(`${this.beneficiaryBase}/commands/beneficiaries`, payload);
  }

  getTransfers(): Observable<Transfer[]> {
    return this.http.get<Transfer[]>(`${this.transferBase}/queries/transfers`);
  }

  createTransfer(payload: Transfer): Observable<{ transferId: string }> {
    return this.http.post<{ transferId: string }>(`${this.transferBase}/commands/transfers`, payload);
  }

  updateTransferStatus(id: string, status: string, reason: string): Observable<string> {
    return this.http.put(`${this.transferBase}/commands/transfers/${id}/status`, { status, reason }, { responseType: "text" });
  }

  chat(message: string): Observable<any> {
    return this.http.post<any>(`${this.chatBase}/api/chat`, { message });
  }
}