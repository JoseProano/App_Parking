import { PersonaResponse, VehiculoResponse } from "./interfaces/interfaces";
import {  FetchClient } from "../utils/fetchCliente";

export class PersonaService {
  private baseUrl: string;

  constructor(baseUrl: string) {
    this.baseUrl = process.env.PERSONA_SERVICE_URL || 'http://localhost:8080';
    if (!this.baseUrl) {
      throw new Error('No se econtraron las variables de entorno .env para Persona Service');
    }
  }

  getPersonaByIdentificacion = async (identificacion: string): Promise<PersonaResponse | null> => {
    const url = `${this.baseUrl}/personas/${identificacion}`;
    return await FetchClient.get<PersonaResponse | null>(url);
  };

  getVehiculoByPlaca = async (placa: string): Promise<VehiculoResponse | null> => {
    const url = `${this.baseUrl}/vehiculos/${placa}`;
    return await FetchClient.get<VehiculoResponse | null>(url);
  };
  /**
   * Verifica si un vehículo pertenece a una persona específica.
   * @param personaId - ID de la persona
   * @param vehiculoId - ID del vehículo
   * @returns Promise con booleano indicando si pertenece
   */
  validateVehiculoBelongsToPersona = async (personaId: string, vehiculoId: string): Promise<boolean> => {
    const url = `${this.baseUrl}/vehiculos/propietario/${personaId}`;
    const vehiculos = await FetchClient.get<VehiculoResponse[]>(url);
    
    return vehiculos.some(v => v.id === vehiculoId);
  };
}