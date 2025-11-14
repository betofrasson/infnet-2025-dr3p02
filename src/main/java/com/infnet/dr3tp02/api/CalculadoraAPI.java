package com.infnet.dr3tp02.api;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/calculadora")
public class CalculadoraAPI {

    @RequestMapping(value = "/adicao", method = {RequestMethod.GET, RequestMethod.POST})
    public double adicao(@RequestParam double valor1, @RequestParam double valor2) {
        return valor1 + valor2;
    }

    @RequestMapping(value = "/subtracao", method = {RequestMethod.GET, RequestMethod.POST})
    public double subtracao(@RequestParam double valor1, @RequestParam double valor2) {
        return valor1 - valor2;
    }

    @RequestMapping(value = "/divisao", method = {RequestMethod.GET, RequestMethod.POST})
    public double divisao(@RequestParam double valor1, @RequestParam double valor2) {
        return valor1 / valor2;
    }

    @RequestMapping(value = "/multiplicacao", method = {RequestMethod.GET, RequestMethod.POST})
    public double multiplicacao(@RequestParam double valor1, @RequestParam double valor2) {
        return valor1 * valor2;
    }

    @RequestMapping(value = "/exponenciacao", method = {RequestMethod.GET, RequestMethod.POST})
    public double exponenciacao(@RequestParam double valor1, @RequestParam double valor2) {
        return Math.pow(valor1, valor2);
    }

}
