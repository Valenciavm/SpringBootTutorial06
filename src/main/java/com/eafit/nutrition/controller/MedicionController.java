package com.eafit.nutrition.controller;

import com.eafit.nutrition.model.Medicion;
import com.eafit.nutrition.service.MedicionServiceConstructor;
import com.eafit.nutrition.service.MedicionServiceAutowired;
import com.eafit.nutrition.service.MedicionServiceSetter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/mediciones")
public class MedicionController {

    // Inyección por constructor
    private final MedicionServiceConstructor constructorService;

    // Inyección por campo
    @Autowired
    private MedicionServiceAutowired autowiredService;

    // Inyección por setter
    private MedicionServiceSetter setterService;

    // Constructor para inyección por constructor
    public MedicionController(MedicionServiceConstructor constructorService) {
        this.constructorService = constructorService;
    }

    // Método para inyectar por setter
    @Autowired
    public void setSetterService(MedicionServiceSetter setterService) {
        this.setterService = setterService;
    }

    @GetMapping("/constructor")
    public ResponseEntity<List<Medicion>> getAllMedicionesConstructor() {
        return ResponseEntity.ok(constructorService.findAll());
    }
    
    @GetMapping("/autowired")
    public ResponseEntity<List<Medicion>> getAllMedicionesAutowired() {
        return ResponseEntity.ok(autowiredService.findAll());
    }
    
    @GetMapping("/setter")
    public ResponseEntity<List<Medicion>> getAllMedicionesSetter() {
        return ResponseEntity.ok(setterService.findAll());
    }
    
    @GetMapping("/compare/{id}")
    public ResponseEntity<Map<String, Object>> compareMedicionById(@PathVariable Long id) {
        Optional<Medicion> constructorResult = constructorService.findById(id);
        Optional<Medicion> autowiredResult = autowiredService.findById(id);
        Optional<Medicion> setterResult = setterService.findById(id);
        
        Map<String, Object> response = new HashMap<>();
        response.put("constructorService", constructorResult.orElse(null));
        response.put("autowiredService", autowiredResult.orElse(null));
        response.put("setterService", setterResult.orElse(null));
        
        return ResponseEntity.ok(response);
    }

    // Endpoint para comparar las últimas mediciones usando los diferentes servicios
    @GetMapping("/compare/paciente/{pacienteId}/ultima-medicion")
    public ResponseEntity<Map<String, Object>> compareLastMedicion(@PathVariable Long pacienteId) {
        Map<String, Object> response = new HashMap<>();

        // Se obtienen los resultados de los diferentes servicios
        response.put("constructorService", constructorService.findLastMedicionByPacienteId(pacienteId).orElse(null));
        response.put("autowiredService", autowiredService.findLastMedicionByPacienteId(pacienteId).orElse(null));
        response.put("setterService", setterService.findLastMedicionByPacienteId(pacienteId).orElse(null));

        return ResponseEntity.ok(response);
    }

    
}
