package ec.edu.espe.ms_clientes.util;

import java.time.LocalDate;
import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import ec.edu.espe.ms_clientes.dto.mapper.PersonaMapper;
import ec.edu.espe.ms_clientes.dto.mapper.VehiculoMapper;
import ec.edu.espe.ms_clientes.dto.request.AutoFamiliarRequestDto;
import ec.edu.espe.ms_clientes.dto.request.MotoRequestDto;
import ec.edu.espe.ms_clientes.dto.request.PersonaJuridicaRequestDto;
import ec.edu.espe.ms_clientes.dto.request.PersonaNaturalRequestDto;
import ec.edu.espe.ms_clientes.dto.response.AutoFamiliarResponseDto;
import ec.edu.espe.ms_clientes.dto.response.MotoResponseDto;
import ec.edu.espe.ms_clientes.dto.response.PersonaJuridicaResponseDto;
import ec.edu.espe.ms_clientes.dto.response.PersonaNaturalResponseDto;
import ec.edu.espe.ms_clientes.model.AutoFamiliar;
import ec.edu.espe.ms_clientes.model.Moto;
import ec.edu.espe.ms_clientes.model.PersonaJuridica;
import ec.edu.espe.ms_clientes.model.PersonaNatural;
import ec.edu.espe.ms_clientes.repository.PersonaRepository;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;

import java.util.Set;

// @Component // Deshabilitado - menú de prueba no necesario
public class PruebaConsola implements CommandLineRunner {

    @Autowired
    private PersonaRepository personaRepository;

    @Autowired
    private Validator validator;

    private PersonaMapper personaMapper = new PersonaMapper();

    @Override
    public void run(String... args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        boolean continuar = true;

        System.out.println("╔════════════════════════════════════════════╗");
        System.out.println("║  SISTEMA DE GESTIÓN DE PERSONAS Y         ║");
        System.out.println("║  VEHÍCULOS - PRUEBA DE DTOs Y VALIDACIONES║");
        System.out.println("╚════════════════════════════════════════════╝\n");

        while (continuar) {
            System.out.println("\n┌─────────────────────────┐");
            System.out.println("│     MENÚ PRINCIPAL      │");
            System.out.println("└─────────────────────────┘");
            System.out.println("1. 👤 Validar Persona Natural (con DTOs)");
            System.out.println("2. 🏢 Validar Persona Jurídica (con DTOs)");
            System.out.println("3. 🏍️  Validar Moto (con DTOs)");
            System.out.println("4. 🚗 Validar Auto Familiar (con DTOs)");
            System.out.println("5. 📋 Ver Mappers en acción");
            System.out.println("6. ❌ Salir");
            System.out.print("\n➤ Seleccione una opción: ");

            int opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    validarPersonaNaturalConDto(scanner);
                    break;
                case 2:
                    validarPersonaJuridicaConDto(scanner);
                    break;
                case 3:
                    validarMotoConDto(scanner);
                    break;
                case 4:
                    validarAutoFamiliarConDto(scanner);
                    break;
                case 5:
                    demostrarMappers(scanner);
                    break;
                case 6:
                    continuar = false;
                    System.out.println("\n✅ ¡Hasta luego! Sistema cerrado correctamente.");
                    break;
                default:
                    System.out.println("\n❌ Opción inválida. Intente nuevamente.");
            }
        }

        scanner.close();
    }

    private void validarPersonaNaturalConDto(Scanner scanner) {
        System.out.println("\n╔═══════════════════════════════════╗");
        System.out.println("║    VALIDACIÓN PERSONA NATURAL     ║");
        System.out.println("╚═══════════════════════════════════╝");
        
        PersonaNaturalRequestDto dto = new PersonaNaturalRequestDto();

        System.out.print("📝 Cédula (10 dígitos): ");
        dto.setIdentificacion(scanner.nextLine());

        System.out.print("📝 Nombre: ");
        dto.setNombre(scanner.nextLine());

        System.out.print("📝 Apellido: ");
        dto.setApellido(scanner.nextLine());

        System.out.print("📝 Género (MASCULINO/FEMENINO): ");
        dto.setGenero(scanner.nextLine().toUpperCase());

        System.out.print("📝 Estado Civil (SOLTERO/CASADO/DIVORCIADO/VIUDO/UNION_LIBRE): ");
        dto.setEstadoCivil(scanner.nextLine().toUpperCase());

        System.out.print("📝 Teléfono (0987654321 o +593987654321): ");
        dto.setTelefono(scanner.nextLine());

        System.out.print("📝 Email: ");
        dto.setEmail(scanner.nextLine());

        System.out.print("📝 Dirección: ");
        dto.setDireccion(scanner.nextLine());

        dto.setFechaNacimiento(LocalDate.of(1990, 5, 15));

        System.out.println("\n┌─────────────────────────────────┐");
        System.out.println("│  VALIDANDO DTO...               │");
        System.out.println("└─────────────────────────────────┘");

        Set<ConstraintViolation<PersonaNaturalRequestDto>> violations = validator.validate(dto);

        if (violations.isEmpty()) {
            System.out.println("✅ DTO VÁLIDO - Todas las validaciones pasaron");
            
            PersonaNatural entity = personaMapper.toEntity(dto);
            
            System.out.println("\n┌─────────────────────────────────┐");
            System.out.println("│  VALIDANDO CÉDULA...            │");
            System.out.println("└─────────────────────────────────┘");
            
            if (entity.validarIdentificacion()) {
                System.out.println("✅ Cédula ecuatoriana VÁLIDA");
                
                PersonaNaturalResponseDto response = personaMapper.toPersonaNaturalDto(entity);
                
                System.out.println("\n┌─────────────────────────────────┐");
                System.out.println("│  DATOS MAPEADOS (Response DTO)  │");
                System.out.println("└─────────────────────────────────┘");
                System.out.println("Nombre Completo: " + response.getNombre());
                System.out.println("Identificación: " + response.getIdentificacion());
                System.out.println("Género: " + response.getGenero());
                System.out.println("Estado Civil: " + response.getEstadoCivil());
                System.out.println("Email: " + response.getEmail());
                System.out.println("Teléfono: " + response.getTelefono());
                System.out.println("Tipo: " + response.getTipoPersona());
            } else {
                System.out.println("❌ Cédula ecuatoriana INVÁLIDA");
            }
        } else {
            System.out.println("❌ DTO INVÁLIDO - Errores encontrados:\n");
            for (ConstraintViolation<PersonaNaturalRequestDto> violation : violations) {
                System.out.println("  ⚠️  " + violation.getPropertyPath() + ": " + violation.getMessage());
            }
        }
    }

    private void validarPersonaJuridicaConDto(Scanner scanner) {
        System.out.println("\n╔═══════════════════════════════════╗");
        System.out.println("║   VALIDACIÓN PERSONA JURÍDICA     ║");
        System.out.println("╚═══════════════════════════════════╝");
        
        PersonaJuridicaRequestDto dto = new PersonaJuridicaRequestDto();

        System.out.print("📝 RUC (13 dígitos, termina en 001): ");
        dto.setIdentificacion(scanner.nextLine());

        System.out.print("📝 Razón Social: ");
        dto.setRazonSocial(scanner.nextLine());

        System.out.print("📝 Nombre Comercial: ");
        dto.setNombre(scanner.nextLine());

        System.out.println("\n📋 Actividades Económicas:");
        System.out.println("   COMERCIO | SERVICIOS | INDUSTRIA | AGRICULTURA");
        System.out.println("   CONSTRUCCION | TECNOLOGIA | EDUCACION | SALUD");
        System.out.println("   TRANSPORTE | TURISMO");
        System.out.print("📝 Actividad Económica: ");
        dto.setActividadEconomica(scanner.nextLine().toUpperCase());

        System.out.print("📝 Representante Legal: ");
        dto.setRepresentanteLegal(scanner.nextLine());

        System.out.print("📝 Teléfono: ");
        dto.setTelefono(scanner.nextLine());

        System.out.print("📝 Email: ");
        dto.setEmail(scanner.nextLine());

        System.out.print("📝 Dirección: ");
        dto.setDireccion(scanner.nextLine());

        dto.setFechaConstitucion(LocalDate.of(2020, 3, 10));

        System.out.println("\n┌─────────────────────────────────┐");
        System.out.println("│  VALIDANDO DTO...               │");
        System.out.println("└─────────────────────────────────┘");

        Set<ConstraintViolation<PersonaJuridicaRequestDto>> violations = validator.validate(dto);

        if (violations.isEmpty()) {
            System.out.println("✅ DTO VÁLIDO - Todas las validaciones pasaron");
            
            PersonaJuridica entity = personaMapper.toEntity(dto);
            
            System.out.println("\n┌─────────────────────────────────┐");
            System.out.println("│  VALIDANDO RUC...               │");
            System.out.println("└─────────────────────────────────┘");
            
            if (entity.validarIdentificacion()) {
                System.out.println("✅ RUC ecuatoriano VÁLIDO");
                
                PersonaJuridicaResponseDto response = personaMapper.toPersonaJuridicaDto(entity);
                
                System.out.println("\n┌─────────────────────────────────┐");
                System.out.println("│  DATOS MAPEADOS (Response DTO)  │");
                System.out.println("└─────────────────────────────────┘");
                System.out.println("Razón Social: " + response.getRazonSocial());
                System.out.println("RUC: " + response.getIdentificacion());
                System.out.println("Actividad Económica: " + response.getActividadEconomica());
                System.out.println("Representante: " + response.getRepresentanteLegal());
                System.out.println("Email: " + response.getEmail());
                System.out.println("Tipo: " + response.getTipoPersona());
            } else {
                System.out.println("❌ RUC ecuatoriano INVÁLIDO");
            }
        } else {
            System.out.println("❌ DTO INVÁLIDO - Errores encontrados:\n");
            for (ConstraintViolation<PersonaJuridicaRequestDto> violation : violations) {
                System.out.println("  ⚠️  " + violation.getPropertyPath() + ": " + violation.getMessage());
            }
        }
    }

    private void validarMotoConDto(Scanner scanner) {
        System.out.println("\n╔═══════════════════════════════════╗");
        System.out.println("║       VALIDACIÓN DE MOTO          ║");
        System.out.println("╚═══════════════════════════════════╝");
        
        MotoRequestDto dto = new MotoRequestDto();

        System.out.print("📝 Placa (Formato: ABC-1234): ");
        dto.setPlaca(scanner.nextLine().toUpperCase());

        System.out.print("📝 Marca: ");
        dto.setMarca(scanner.nextLine());

        System.out.print("📝 Modelo: ");
        dto.setModelo(scanner.nextLine());

        System.out.print("📝 Cilindrada (cc): ");
        dto.setCilindrada(scanner.nextInt());

        System.out.print("📝 Año de fabricación: ");
        dto.setAnioFabricacion(scanner.nextInt());
        scanner.nextLine();

        System.out.print("📝 Color: ");
        dto.setColor(scanner.nextLine());

        System.out.println("\n📋 Tipos de Moto:");
        System.out.println("   DEPORTIVA | SCOOTER | TOURING | ENDURO");
        System.out.println("   CHOPPER | CRUCERO | NAKED");
        System.out.print("📝 Tipo de Moto: ");
        dto.setTipo(scanner.nextLine().toUpperCase());

        System.out.print("📝 ¿Tiene casco? (true/false): ");
        dto.setTieneCasco(scanner.nextBoolean());
        scanner.nextLine();

        System.out.println("\n⚠️  Nota: Para simplificar, usaremos un ID de propietario ficticio");

        System.out.println("\n┌─────────────────────────────────┐");
        System.out.println("│  VALIDANDO DTO...               │");
        System.out.println("└─────────────────────────────────┘");

        Set<ConstraintViolation<MotoRequestDto>> violations = validator.validate(dto);

        if (violations.isEmpty()) {
            System.out.println("✅ DTO VÁLIDO - Todas las validaciones pasaron");
            
            System.out.println("\n┌─────────────────────────────────┐");
            System.out.println("│  DATOS VALIDADOS DEL DTO        │");
            System.out.println("└─────────────────────────────────┘");
            System.out.println("Placa: " + dto.getPlaca());
            System.out.println("Marca: " + dto.getMarca());
            System.out.println("Modelo: " + dto.getModelo());
            System.out.println("Cilindrada: " + dto.getCilindrada() + " cc");
            System.out.println("Año: " + dto.getAnioFabricacion());
            System.out.println("Color: " + dto.getColor());
            System.out.println("Tipo: " + dto.getTipo());
            System.out.println("Tiene Casco: " + (dto.getTieneCasco() ? "Sí" : "No"));
            
            System.out.println("\n✨ El mapper convertiría '" + dto.getTipo() + "' al enum TipoMoto." + dto.getTipo());
        } else {
            System.out.println("❌ DTO INVÁLIDO - Errores encontrados:\n");
            for (ConstraintViolation<MotoRequestDto> violation : violations) {
                System.out.println("  ⚠️  " + violation.getPropertyPath() + ": " + violation.getMessage());
            }
        }
    }

    private void validarAutoFamiliarConDto(Scanner scanner) {
        System.out.println("\n╔═══════════════════════════════════╗");
        System.out.println("║    VALIDACIÓN DE AUTO FAMILIAR    ║");
        System.out.println("╚═══════════════════════════════════╝");
        
        AutoFamiliarRequestDto dto = new AutoFamiliarRequestDto();

        System.out.print("📝 Placa (Formato: ABC-1234): ");
        dto.setPlaca(scanner.nextLine().toUpperCase());

        System.out.print("📝 Marca: ");
        dto.setMarca(scanner.nextLine());

        System.out.print("📝 Modelo: ");
        dto.setModelo(scanner.nextLine());

        System.out.print("📝 Cilindrada (cc): ");
        dto.setCilindrada(scanner.nextInt());

        System.out.print("📝 Año de fabricación: ");
        dto.setAnioFabricacion(scanner.nextInt());
        scanner.nextLine();

        System.out.print("📝 Color: ");
        dto.setColor(scanner.nextLine());

        System.out.println("\n📋 Tipos de Auto:");
        System.out.println("   SEDAN | HATCHBACK | SUV | PICKUP");
        System.out.println("   COUPE | CONVERTIBLE | MINIVAN | CAMIONETA");
        System.out.print("📝 Tipo de Auto: ");
        dto.setTipo(scanner.nextLine().toUpperCase());

        System.out.println("\n📋 Tipos de Combustible:");
        System.out.println("   GASOLINA | DIESEL | ELECTRICO | HIBRIDO");
        System.out.println("   GAS_NATURAL | GLP");
        System.out.print("📝 Combustible: ");
        dto.setCombustible(scanner.nextLine().toUpperCase());

        System.out.print("📝 Número de puertas (2-5): ");
        dto.setPuertas(scanner.nextInt());

        System.out.print("📝 Capacidad del maletero (litros): ");
        dto.setCapacidadMaletero(scanner.nextInt());

        System.out.print("📝 Número de ocupantes (2-9): ");
        dto.setOcupantes(scanner.nextInt());
        scanner.nextLine();

        System.out.println("\n┌─────────────────────────────────┐");
        System.out.println("│  VALIDANDO DTO...               │");
        System.out.println("└─────────────────────────────────┘");

        Set<ConstraintViolation<AutoFamiliarRequestDto>> violations = validator.validate(dto);

        if (violations.isEmpty()) {
            System.out.println("✅ DTO VÁLIDO - Todas las validaciones pasaron");
            
            System.out.println("\n┌─────────────────────────────────┐");
            System.out.println("│  DATOS VALIDADOS DEL DTO        │");
            System.out.println("└─────────────────────────────────┘");
            System.out.println("Placa: " + dto.getPlaca());
            System.out.println("Marca: " + dto.getMarca());
            System.out.println("Modelo: " + dto.getModelo());
            System.out.println("Cilindrada: " + dto.getCilindrada() + " cc");
            System.out.println("Año: " + dto.getAnioFabricacion());
            System.out.println("Color: " + dto.getColor());
            System.out.println("Tipo: " + dto.getTipo());
            System.out.println("Combustible: " + dto.getCombustible());
            System.out.println("Puertas: " + dto.getPuertas());
            System.out.println("Maletero: " + dto.getCapacidadMaletero() + " L");
            System.out.println("Ocupantes: " + dto.getOcupantes());
            
            System.out.println("\n✨ El mapper convertiría:");
            System.out.println("   • '" + dto.getTipo() + "' → enum TipoAuto." + dto.getTipo());
            System.out.println("   • '" + dto.getCombustible() + "' → enum TipoCombustible." + dto.getCombustible());
        } else {
            System.out.println("❌ DTO INVÁLIDO - Errores encontrados:\n");
            for (ConstraintViolation<AutoFamiliarRequestDto> violation : violations) {
                System.out.println("  ⚠️  " + violation.getPropertyPath() + ": " + violation.getMessage());
            }
        }
    }

    private void demostrarMappers(Scanner scanner) {
        System.out.println("\n╔═══════════════════════════════════╗");
        System.out.println("║   DEMOSTRACIÓN DE MAPPERS         ║");
        System.out.println("╚═══════════════════════════════════╝");
        
        System.out.println("\n📌 Ejemplo: PersonaNatural DTO → Entity → Response DTO");
        
        PersonaNaturalRequestDto requestDto = new PersonaNaturalRequestDto();
        requestDto.setIdentificacion("1713175071");
        requestDto.setNombre("Juan");
        requestDto.setApellido("Pérez");
        requestDto.setGenero("MASCULINO");
        requestDto.setEstadoCivil("SOLTERO");
        requestDto.setTelefono("0987654321");
        requestDto.setEmail("juan.perez@example.com");
        requestDto.setDireccion("Quito, Ecuador");
        requestDto.setFechaNacimiento(LocalDate.of(1990, 1, 1));
        
        System.out.println("\n1️⃣  Request DTO:");
        System.out.println("   Nombre: " + requestDto.getNombre());
        System.out.println("   Género: " + requestDto.getGenero() + " (String)");
        
        PersonaNatural entity = personaMapper.toEntity(requestDto);
        
        System.out.println("\n2️⃣  Entity (mapeado):");
        System.out.println("   Nombre: " + entity.getNombre());
        System.out.println("   Género: " + entity.getGenero() + " (Enum)");
        System.out.println("   Cédula válida: " + entity.validarIdentificacion());
        
        PersonaNaturalResponseDto responseDto = personaMapper.toPersonaNaturalDto(entity);
        
        System.out.println("\n3️⃣  Response DTO:");
        System.out.println("   Nombre Completo: " + responseDto.getNombre());
        System.out.println("   Género: " + responseDto.getGenero() + " (String desde Enum)");
        System.out.println("   Tipo Persona: " + responseDto.getTipoPersona());
        
        System.out.println("\n✅ Conversión exitosa: String → Enum → String");
    }
}
