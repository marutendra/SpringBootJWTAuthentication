package com.SpringSecurity.SpringSecurity.Controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/rooms")
public class RoomsController {

    @PostMapping()
    public String addrooms(){
        return "romms added!!";

    }
    @GetMapping("/clean")
         public String clean(){
             return " room cleaned !!!";
    }
    @GetMapping("fetch/{id}")
    public String fetch( @PathVariable Long id ){
        return "rooms no: "+ id+ " fetched!!";
    }

}
