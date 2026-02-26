package com.example.myfisrtwebservice;

import org.apache.axis.client.Call;
import org.apache.axis.client.Service;
import org.apache.axis.encoding.XMLType;
import org.apache.axis.utils.Options;
import javax.xml.rpc.ParameterMode;

/**
 * Client Java pour le Web Service Calculator.
 *
 * Usage : CalcClient add|subtract num1 num2
 * Exemple : CalcClient add 5 3  -> Resultat : 8
 *
 * Pour executer dans IntelliJ :
 *   Run -> Edit Configurations -> Program arguments : add 5 3
 */
public class CalcClient {

    public static void main(String[] args) throws Exception {

        String endpoint = "http://localhost:8080/myFisrtWebService/Calculator.jws";

        // Vérification directe des arguments (sans passer par Options)
        if (args == null || args.length != 3) {
            System.out.println("Usage: CalcClient add|subtract num1 num2");
            System.out.println("Exemple: CalcClient add 5 3");
            return;
        }

        String method = args[0];
        if (!(method.equals("add") || method.equals("subtract"))) {
            System.out.println("Methode invalide. Utilisez: add ou subtract");
            return;
        }

        Integer i1 = Integer.valueOf(args[1]);
        Integer i2 = Integer.valueOf(args[2]);

        Service service = new Service();
        Call    call    = (Call) service.createCall();

        call.setTargetEndpointAddress(new java.net.URL(endpoint));
        call.setOperationName(method);
        call.addParameter("op1", XMLType.XSD_INT, ParameterMode.IN);
        call.addParameter("op2", XMLType.XSD_INT, ParameterMode.IN);
        call.setReturnType(XMLType.XSD_INT);

        Integer ret = (Integer) call.invoke(new Object[]{ i1, i2 });
        System.out.println("Resultat : " + ret);
    }
}
