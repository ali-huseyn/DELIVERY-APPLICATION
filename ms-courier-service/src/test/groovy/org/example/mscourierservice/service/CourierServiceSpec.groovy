package org.example.mscourierservice.service

import org.example.mscourierservice.dto.CourierRequestDto
import org.example.mscourierservice.entity.CourierEntity

import org.example.mscourierservice.mapper.CourierMapper
import org.example.mscourierservice.repository.CourierRepository
import spock.lang.Specification

class CourierServiceSpec extends Specification {
    private CourierRepository courierRepository
    private CourierMapper courierMapper

    private CourierService courierService

    def setup() {
        courierRepository = Mock()
        courierMapper = Mock()
        courierService = new CourierService(courierRepository, courierMapper)
    }

    def "should create courier"(){

        given:
        def courierRequestDto=new CourierRequestDto()

        courierRequestDto.setEmail("123@gmail.com")
        courierRequestDto.setName("ali")

        def courier=new CourierEntity()

        when:
        courierService.createCourier(courierRequestDto)
        then:
        1*courierMapper.toEntity(courierRequestDto)>>courier
        1*courierRepository.save(courier)

    }
    def "should get Couriers"(){

    }
}

