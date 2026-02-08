package com.burakbaslik.spring_data_jpa.services.impl;

import com.burakbaslik.spring_data_jpa.dto.DtoHome;
import com.burakbaslik.spring_data_jpa.dto.DtoRoom;
import com.burakbaslik.spring_data_jpa.entity.Home;
import com.burakbaslik.spring_data_jpa.entity.Room;
import com.burakbaslik.spring_data_jpa.repository.HomeRepository;
import com.burakbaslik.spring_data_jpa.services.IHomeService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class HomeServiceImpl implements IHomeService {
    @Autowired
    private HomeRepository homeRepository;

    @Override
    public DtoHome findHomeById(Long id) {
        DtoHome dtoHome = new DtoHome();
        dtoHome.setRooms(new ArrayList<>());
        Optional<Home> optional = homeRepository.findById(id);
        if(!optional.isPresent()) {
            return null;
        }

        Home home = optional.get();
        List<Room> rooms = home.getRooms();
        BeanUtils.copyProperties(home, dtoHome);
        if(rooms != null && !rooms.isEmpty()) {
            for (Room room : rooms) {
                DtoRoom dtoRoom = new DtoRoom();
                BeanUtils.copyProperties(room, dtoRoom);
                dtoHome.getRooms().add(dtoRoom);
            }
        }

        return dtoHome;
    }
}
