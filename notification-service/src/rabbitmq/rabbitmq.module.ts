import { Module } from '@nestjs/common';
import { RabbitmqService } from './rabbitmq.service';
import { NotificationModule } from '../notifications/notification.module';

@Module({
  imports: [NotificationModule],
  providers: [RabbitmqService],
})
export class RabbitmqModule {}