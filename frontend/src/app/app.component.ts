import { Component, OnInit } from "@angular/core";
import { CommonModule } from "@angular/common";
import { FormsModule } from "@angular/forms";
import { ApiService, Beneficiary, Transfer } from "./api.service";

@Component({
  selector: "app-root",
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: "./app.component.html"
})
export class AppComponent implements OnInit {
  tab: "beneficiaries" | "transfers" | "chat" = "beneficiaries";
  beneficiaries: Beneficiary[] = [];
  transfers: Transfer[] = [];
  notice = "";

  beneficiaryForm: Beneficiary = { nom: "", prenom: "", rib: "", type: "PHYSIQUE" };
  transferForm: Transfer = { beneficiaryId: "", sourceRib: "", amount: 0, description: "", type: "NORMAL" };

  chatMessage = "liste des beneficiaires";
  chatResponse: any = null;

  constructor(private api: ApiService) {}

  ngOnInit(): void {
    this.loadBeneficiaries();
    this.loadTransfers();
  }

  loadBeneficiaries(): void {
    this.api.getBeneficiaries().subscribe({
      next: (data) => (this.beneficiaries = data || []),
      error: () => (this.beneficiaries = [])
    });
  }

  loadTransfers(): void {
    this.api.getTransfers().subscribe({
      next: (data) => (this.transfers = data || []),
      error: () => (this.transfers = [])
    });
  }

  createBeneficiary(): void {
    this.notice = "";
    this.api.createBeneficiary(this.beneficiaryForm).subscribe({
      next: (res) => {
        this.notice = "Beneficiaire cree avec l'identifiant " + res.beneficiaryId;
        this.beneficiaryForm = { nom: "", prenom: "", rib: "", type: "PHYSIQUE" };
        setTimeout(() => this.loadBeneficiaries(), 800);
      },
      error: (err) => (this.notice = "Erreur: " + (err?.error?.error || "creation beneficiaire impossible"))
    });
  }

  createTransfer(): void {
    this.notice = "";
    const payload: Transfer = { ...this.transferForm, amount: Number(this.transferForm.amount) };
    this.api.createTransfer(payload).subscribe({
      next: (res) => {
        this.notice = "Virement cree avec l'identifiant " + res.transferId;
        this.transferForm = { beneficiaryId: "", sourceRib: "", amount: 0, description: "", type: "NORMAL" };
        setTimeout(() => this.loadTransfers(), 800);
      },
      error: (err) => (this.notice = "Erreur: " + (err?.error?.error || "creation virement impossible"))
    });
  }

  updateStatus(id: string | undefined, status: string): void {
    if (!id) return;
    this.notice = "";
    this.api.updateTransferStatus(id, status, "Mise a jour depuis l interface web").subscribe({
      next: () => {
        this.notice = "Statut du virement mis a jour.";
        setTimeout(() => this.loadTransfers(), 800);
      },
      error: (err) => (this.notice = "Erreur: " + (err?.error?.error || "mise a jour impossible"))
    });
  }

  sendChat(): void {
    this.api.chat(this.chatMessage).subscribe({
      next: (res) => (this.chatResponse = res),
      error: (err) => (this.chatResponse = { error: err?.message || "Erreur" })
    });
  }

  statusClass(status: string | undefined): string {
    return (status || "").toLowerCase();
  }
}