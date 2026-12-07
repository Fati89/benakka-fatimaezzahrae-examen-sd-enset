export interface Beneficiary {
  id?: string;
  firstName?: string;
  lastName?: string;
  rib?: string;
  personType?: string;
}
export interface Transfer {
  id?: string;
  beneficiaryId?: string;
  debitAccountRib?: string;
  amount?: number;
  description?: string;
  date?: string;
  type?: string;
  status?: string;
  beneficiary?: Beneficiary;
}

export enum RequestStatus{
  SUCCESS = 0 , ERROR = 1
}

export interface TransferListState {
  transfers? : Transfer[],
  status? : RequestStatus,
  errorMessage? : string
}
