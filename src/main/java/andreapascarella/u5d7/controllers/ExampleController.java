package andreapascarella.u5d7.controllers;

import andreapascarella.u5d7.payloads.NewUserPayload;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/examples")
public class ExampleController {

    @GetMapping
    public String getExample1() {
        return "Ciao sono l'endpoint che risponde alle richieste GET su http://localhost:3001/examples";
    }

    @GetMapping("/getExample")
    public String getExample() {
        return "Ciao sono l'endpoint che risponde alle richieste GET su http://localhost:3001/examples/getExample";
    }

    @PostMapping("/postExample")
    public String postExample() {
        return "Ciao sono l'endpoint che risponde alle richieste POST su http://localhost:3001/examples/postExample";
    }

    @PutMapping("/putExample")
    public String putExample() {
        return "Ciao sono l'endpoint che risponde alle richieste PUT su http://localhost:3001/examples/putExample";
    }

    @PatchMapping("/patchExample")
    public String patchExample() {
        return "Ciao sono l'endpoint che risponde alle richieste PATCH su http://localhost:3001/examples/patchExample";
    }

    @DeleteMapping("/deleteExample")
    public String deleteExample() {
        return "Ciao sono l'endpoint che risponde alle richieste DELETE su http://localhost:3001/examples/deleteExample";
    }

    //***********************************************************QUERY PARAMETERS**********************************************************

    @GetMapping("/queryParametersExample")
    public String queryParametersExample(@RequestParam String name, @RequestParam String surname, @RequestParam(required = false) Integer age) {
        return "I parametri inseriti sono " + name + ", " + surname + ", " + age;
    }

    //***********************************************************PATH PARAMETERS************************************************************

    @GetMapping("/pathParameterExample/{pathParameter}")
    public String pathParameterExample(@PathVariable String pathParameter) {
        return "Il parametro che hai inserito é " + pathParameter;
    }

    //*********************************************************REQUEST BODY****************************************************************
    @PostMapping("/requestBodyExample")
    public String requestBodyExample(@RequestBody NewUserPayload body) {
        System.out.println(body);
        return "";
    }
}
