//package com.cs466.RESUMEBUILDER.service;
//
//import com.cs466.RESUMEBUILDER.data_transfer_objects.AwardDto;
//import com.cs466.RESUMEBUILDER.db_tables.AppUser;
//import com.cs466.RESUMEBUILDER.db_tables.Award;
//import com.cs466.RESUMEBUILDER.entity_mappers.AwardMapper;
//import com.cs466.RESUMEBUILDER.repositories.AppUserRepository;
//import com.cs466.RESUMEBUILDER.repositories.AwardRepository;
//import org.springframework.stereotype.Service;
//import org.springframework.transaction.annotation.Transactional;
//
//import java.util.*;
//import java.util.stream.Collectors;
//
//@Service
//public class AwardService {
//
//    private final AwardRepository awardRepository;
//    private final AppUserRepository appUserRepository;
//    private final AwardMapper awardMapper;
//
//    public AwardService(AwardRepository awardRepository,
//                        AppUserRepository appUserRepository,
//                        AwardMapper awardMapper) {
//        this.awardRepository = awardRepository;
//        this.appUserRepository = appUserRepository;
//        this.awardMapper = awardMapper;
//    }
//
//    /* ---------------------------
//       Create
//       --------------------------- */
//
//    @Transactional
//    public AwardDto createOne(String username, AwardDto dto) {
//        AppUser user = getUserOrThrow(username);
//        Award entity = awardMapper.toEntity(dto, user);
//        normalizeDefaults(entity);
//        Award saved = awardRepository.save(entity);
//        return awardMapper.toDto(saved);
//    }
//
//    @Transactional
//    public List<AwardDto> createAll(String username, List<AwardDto> dtos) {
//        if (dtos == null || dtos.isEmpty()) return Collections.emptyList();
//        AppUser user = getUserOrThrow(username);
//
//        List<Award> entities = dtos.stream()
//                .map(d -> {
//                    Award a = awardMapper.toEntity(d, user);
//                    normalizeDefaults(a);
//                    return a;
//                })
//                .collect(Collectors.toList());
//
//        List<Award> saved = awardRepository.saveAll(entities);
//        return saved.stream().map(awardMapper::toDto).collect(Collectors.toList());
//    }
//
//    /* ---------------------------
//       Read
//       --------------------------- */
//
//    @Transactional(readOnly = true)
//    public List<AwardDto> listByUsername(String username) {
//        List<Award> list = awardRepository.findAllByUser_Username(username);
//        // 排序：position ASC, id ASC（防止 position 相等时抖动）
//        list.sort(Comparator.comparing(Award::getPosition, Comparator.nullsLast(Integer::compareTo))
//                            .thenComparing(Award::getId));
//        return list.stream().map(awardMapper::toDto).collect(Collectors.toList());
//    }
//
//    /* ---------------------------
//       Update
//       --------------------------- */
//
//    @Transactional
//    public AwardDto update(String username, Long awardId, AwardDto patch) {
//        Award existing = getOwnedAwardOrThrow(username, awardId);
//
//        applyDtoToEntity(existing, patch);
//
//        Award saved = awardRepository.save(existing);
//        return awardMapper.toDto(saved);
//    }
//
//    /* ---------------------------
//       Delete
//       --------------------------- */
//
//    @Transactional
//    public void delete(String username, Long awardId) {
//        Award existing = getOwnedAwardOrThrow(username, awardId);
//        awardRepository.delete(existing);
//    }
//
//    /* ---------------------------
//       Reorder positions
//       --------------------------- */
//
//
//    @Transactional
//    public List<AwardDto> reorder(String username, List<Long> orderedIds) {
//        if (orderedIds == null) return listByUsername(username);
//
//        List<Award> mine = awardRepository.findAllByUser_Username(username);
//
//        Map<Long, Award> map = mine.stream().collect(Collectors.toMap(Award::getId, a -> a));
//        for (Long id : orderedIds) {
//            Award a = map.get(id);
//            if (a == null) {
//                throw new IllegalArgumentException("Award not owned by user or not found: id=" + id);
//            }
//        }
//
//        int pos = 0;
//        for (Long id : orderedIds) {
//            Award a = map.get(id);
//            a.setPosition(pos++);
//        }
//
//        List<Award> saved = awardRepository.saveAll(map.values());
//        saved.sort(Comparator.comparing(Award::getPosition, Comparator.nullsLast(Integer::compareTo))
//                             .thenComparing(Award::getId));
//        return saved.stream().map(awardMapper::toDto).collect(Collectors.toList());
//    }
//
//    /* ---------------------------
//       Toggle included
//       --------------------------- */
//
//    @Transactional
//    public AwardDto toggleIncluded(String username, Long awardId, boolean included) {
//        Award existing = getOwnedAwardOrThrow(username, awardId);
//        existing.setIncluded(included);
//        Award saved = awardRepository.save(existing);
//        return awardMapper.toDto(saved);
//    }
//
//    /* ===========================
//       Helpers
//       =========================== */
//
//    private AppUser getUserOrThrow(String username) {
//        return appUserRepository.findUserByUsername(username)
//                .orElseThrow(() -> new IllegalArgumentException("User not found: " + username));
//    }
//
//    private Award getOwnedAwardOrThrow(String username, Long awardId) {
//        Award existing = awardRepository.findById(awardId)
//                .orElseThrow(() -> new NoSuchElementException("Award not found: id=" + awardId));
//        String owner = existing.getUser() != null ? existing.getUser().getUsername() : null;
//        if (!Objects.equals(owner, username)) {
//            throw new SecurityException("Forbidden: award not owned by user " + username);
//        }
//        return existing;
//    }
//
//    private void normalizeDefaults(Award a) {
//        if (a.getIncluded() == null) a.setIncluded(Boolean.TRUE);
//        if (a.getPosition() == null) a.setPosition(0);
//    }
//
//    private void applyDtoToEntity(Award target, AwardDto patch) {
//        if (patch.getAwardType() != null)    target.setAwardType(patch.getAwardType());
//        if (patch.getDescription() != null)  target.setDescription(patch.getDescription());
//        if (patch.getDateReceived() != null) target.setDateReceived(patch.getDateReceived());
//        if (patch.getIncluded() != null)     target.setIncluded(patch.getIncluded());
//        if (patch.getPosition() != null)     target.setPosition(patch.getPosition());
//    }
//}
