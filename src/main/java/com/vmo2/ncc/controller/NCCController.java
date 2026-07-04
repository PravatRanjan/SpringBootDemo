package com.vmo2.ncc.controller;

import com.vmo2.ncc.dto.NccDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/ncc")
public class NCCController {

    @GetMapping("/getEmployee/{surname}")
    public String getEmployeeName(@RequestHeader String authorization,
                                  @RequestParam String name,
                                  @PathVariable String surname){
        return authorization +name+surname;
    }

    @PostMapping("/createEmployee")
    public ResponseEntity<String> saveEmployee(@RequestBody NccDto nccDto){
      return   ResponseEntity.ok("Employye is created");
    }

}
