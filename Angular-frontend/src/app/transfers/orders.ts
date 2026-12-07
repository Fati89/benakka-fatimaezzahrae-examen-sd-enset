import { Component } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { inject } from '@angular/core';
import {AsyncPipe} from '@angular/common';
import {TransferListState, RequestStatus, Transfer} from '../model/transfers.model';
import {catchError, map, Observable, of} from 'rxjs';
import {Loading} from '../services/loading';



@Component({
  imports: [AsyncPipe],
  selector: 'app-transfers',
  styleUrl: './transfers.css',
  templateUrl: './transfers.html',
})
export class Transfers {
  private http = inject(HttpClient);
  public loadService = inject(Loading);

  transfers$:Observable<TransferListState>  = this.http.get<Transfer[]>
  ("http://localhost:8082/query/transfers/all")
    .pipe(
      map(resp => {
        return {transfers:resp, status:RequestStatus.SUCCESS}
      }),
      catchError((err, caught) => {
        return of({status : RequestStatus.ERROR, errorMessage : err.statusText})
      })
    );
  protected readonly RequestStatus = RequestStatus;

}
