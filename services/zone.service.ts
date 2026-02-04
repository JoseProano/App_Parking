import { SpaceResponse, ZoneResponse } from "./interfaces/interfaces";
import {  FetchClient } from "../utils/fetchCliente";

export class ZoneService {
  private baseUrl: string;

  constructor(baseUrl: string) {
    this.baseUrl = process.env.ZONE_SERVICE_URL || 'http://localhost:8080';
    if (!this.baseUrl) {
      throw new Error('No se econtraron las variables de entorno .env para Zone Service');
    }
  }

  getAllZones = async (): Promise<ZoneResponse[]> => {
    const url = `${this.baseUrl}/zones`;
    return await FetchClient.get<ZoneResponse[]>(url);
  };

  getSpacesByZone = async (zoneId: string): Promise<SpaceResponse[]> => {
    const url = `${this.baseUrl}/spaces/zone/${zoneId}`;
    return await FetchClient.get<SpaceResponse[]>(url);
  };

  getAvailableSpace = async (zoneId: string): Promise<SpaceResponse | null> => {
    const url = `${this.baseUrl}/spaces/available`;
    return await FetchClient.get<SpaceResponse | null>(url);
  };
  /**
   * Obtiene todos los espacios disponibles (no ocupados ni reservados).
   * @returns Promise con array de espacios disponibles
   */
  getAvailableSpaces = async (): Promise<SpaceResponse[]> => {
    const url = `${this.baseUrl}/spaces/available`;
    return await FetchClient.get<SpaceResponse[]>(url);
  };
  /**
   * Actualiza el estado de un espacio (por ejemplo, marcarlo como ocupado).
   * @param spaceId - ID del espacio a actualizar
   * @param status - Nuevo estado (AVAILABLE, OCCUPIED, MAINTENANCE)
   * @returns Promise con el espacio actualizado
   */
  updateSpaceStatus = async (spaceId: string, status: string): Promise<SpaceResponse> => {
    const url = `${this.baseUrl}/spaces/${spaceId}/status?status=${status}`;
    return await FetchClient.patch<SpaceResponse>(url, {});
  };

  /**
   * Obtiene una zona por su ID.
   * @param zoneId - ID de la zona
   * @returns Promise con la zona encontrada
   */
  getZoneById = async (zoneId: string): Promise<ZoneResponse> => {
    const url = `${this.baseUrl}/zones/${zoneId}`;
    return await FetchClient.get<ZoneResponse>(url);
  };

  /**
   * Obtiene un espacio por su código.
   * @param code - Código del espacio
   * @returns Promise con el espacio encontrado
   */
  getSpaceByCode = async (code: string): Promise<SpaceResponse> => {
    const url = `${this.baseUrl}/spaces/code/${code}`;
    return await FetchClient.get<SpaceResponse>(url);
  };
}