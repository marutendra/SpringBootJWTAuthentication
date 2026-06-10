package com.SpringSecurity.SpringSecurity.Controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/rooms")
public class RoomsController {

    @PostMapping()
    @PreAuthorize("hasAuthority('ROOM_ADD')")
    public String addrooms(){
        return "romms added!!";

    }
    @GetMapping("/viewall")
    @PreAuthorize("hasAuthority('ROOM_VIEW_ALL')")
    public String viewAll(){
        return " ALL Rooms !!!";
    }
    @GetMapping("fetch/{id}")
    @PreAuthorize("hasAuthority('ROOM_VIEW')")
    public String fetch( @PathVariable Long id ){

        return "rooms no: "+ id+ " fetched!!";
    }

}
