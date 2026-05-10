package com.blog.service;

import com.blog.dto.TagDTO;
import com.blog.entity.Tag;
import com.blog.repository.TagRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TagService {
    
    private final TagRepository tagRepository;
    
    public List<TagDTO> getAllTags() {
        return tagRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public TagDTO getTagById(Long id) {
        Tag tag = tagRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("标签不存在"));
        return convertToDTO(tag);
    }
    
    @Transactional
    public TagDTO createTag(TagDTO dto) {
        if (tagRepository.findByName(dto.getName()).isPresent()) {
            throw new RuntimeException("标签名称已存在");
        }
        
        Tag tag = new Tag();
        tag.setName(dto.getName());
        tag.setColor(dto.getColor());
        
        Tag saved = tagRepository.save(tag);
        return convertToDTO(saved);
    }
    
    @Transactional
    public TagDTO updateTag(Long id, TagDTO dto) {
        Tag tag = tagRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("标签不存在"));
        
        tag.setName(dto.getName());
        tag.setColor(dto.getColor());
        
        Tag saved = tagRepository.save(tag);
        return convertToDTO(saved);
    }
    
    @Transactional
    public void deleteTag(Long id) {
        tagRepository.deleteById(id);
    }
    
    private TagDTO convertToDTO(Tag tag) {
        TagDTO dto = new TagDTO();
        dto.setId(tag.getId());
        dto.setName(tag.getName());
        dto.setColor(tag.getColor());
        dto.setCreatedAt(tag.getCreatedAt());
        return dto;
    }
}
