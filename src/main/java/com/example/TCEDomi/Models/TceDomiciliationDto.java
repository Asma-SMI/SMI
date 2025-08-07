package com.example.TCEDomi.Models;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
public class TceDomiciliationDto {
    private String noPieceClient;
    private String codeCloture;
    private String etat;
    private String codeApurement;

    public TceDomiciliationDto(String noPieceClient, String codeCloture, String etat, String codeApurement) {
        this.noPieceClient = noPieceClient;
        this.codeCloture = codeCloture;
        this.etat = etat;
        this.codeApurement = codeApurement;
    }
    public String getNoPieceClient() { return noPieceClient; }
    public void setNoPieceClient(String noPieceClient) { this.noPieceClient = noPieceClient; }

    public String getCodeCloture() { return codeCloture; }
    public void setCodeCloture(String codeCloture) { this.codeCloture = codeCloture; }

    public String getEtat() { return etat; }
    public void setEtat(String etat) { this.etat = etat; }

    public String getCodeApurement() { return codeApurement; }
    public void setCodeApurement(String codeApurement) { this.codeApurement = codeApurement; }


}
