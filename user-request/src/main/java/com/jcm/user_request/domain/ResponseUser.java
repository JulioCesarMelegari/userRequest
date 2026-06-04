package com.jcm.user_request.domain;

import java.util.List;

import com.jcm.user_request.dto.UserDTO;

public class ResponseUser {

    private List<UserDTO> content;

    public List<UserDTO> getContent() {
        return content;
    }

}
