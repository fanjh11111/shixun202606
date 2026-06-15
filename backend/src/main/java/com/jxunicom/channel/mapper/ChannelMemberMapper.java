package com.jxunicom.channel.mapper;

import com.jxunicom.channel.domain.ChannelMember;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface ChannelMemberMapper {
    List<ChannelMember> selectMemberList(ChannelMember query);
}
