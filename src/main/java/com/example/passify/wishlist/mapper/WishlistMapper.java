package com.example.passify.wishlist.mapper;

import com.example.passify.wishlist.model.dto.WishlistRequest;
import com.example.passify.wishlist.model.dto.WishlistResponse;
import com.example.passify.wishlist.model.entity.Wishlist;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface WishlistMapper {

    @Mapping(source = "user.id", target = "userId")
    @Mapping(source = "user.firstName", target = "userFirstName")
    @Mapping(source = "user.lastName", target = "userLastName")
    @Mapping(source = "country.id", target = "countryId")
    @Mapping(source = "country.name", target = "countryName")
    @Mapping(source = "country.flagUrl", target = "flagUrl")
    WishlistResponse toResponse(Wishlist wishlist);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "user", ignore = true)
    @Mapping(target = "country", ignore = true)
    Wishlist toEntity(WishlistRequest request);

    List<WishlistResponse> toResponseList(List<Wishlist> wishlists);
}