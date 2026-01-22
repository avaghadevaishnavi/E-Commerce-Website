package com.example.hello.service;

import java.util.List;

import com.example.hello.entity.Section;

public interface SectionService {

Section saveseaction(Section section);
Section getsectionById(int s_id);
Section updatesection(int s_id,Section section);
void deletesection(int s_id);
List<Section>getallsection();
}
