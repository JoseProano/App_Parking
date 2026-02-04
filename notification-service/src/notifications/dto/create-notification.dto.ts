import { IsDateString, IsIn, IsNotEmpty, IsObject, IsOptional, IsString, IsUUID } from "class-validator";

export class CreateNotificationDto {
    @IsUUID()
    eventId: string;

    @IsString()
    @IsNotEmpty()
    microservice: string;

    @IsString()
    @IsIn(['CREATE', 'UPDATE', 'DELETE'])
    action: string;

    @IsString()
    entityType: string;

    @IsString()
    entityId: string;

    @IsString()
    message: string;

    @IsDateString()
    eventTimestamp: Date;

    @IsOptional()
    @IsObject()
    data?: Record<string, any>;

    @IsOptional()
    @IsString()
    @IsIn(['INFO', 'WARNING', 'ERROR'])
    severity?: string;
}