package io.reflectoring.com.company.backend.controller;


import io.reflectoring.com.company.backend.RewardDto;
import org.springframework.http.HttpStatus;
//lets you return proper HTTP Status code like 201 created,404 not found like this
import org.springframework.http.ResponseEntity;
//ResponseEntity is a wrapper to return body+status+headers
import org.springframework.web.bind.annotation.*;

//stores rewards in memory(not database)
import java.util.ArrayList;
import java.util.List;

import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


@RestController //this class handles HTTP requests and returns JSON/text directly
@RequestMapping("/rewards") //all API's in this class strat with /rewards
public class RewardController {
    //log is the object we use to print logs
    //RewardController.class means logs will show which class produced the message

    private static final Logger log = LoggerFactory.getLogger(RewardController.class);


    private static List<RewardDto> rewards = new ArrayList<>();
    private static Long nextId = 1L;

  /*  // CREATE - POST
    @PostMapping
    public ResponseEntity<RewardDto> createReward(@RequestBody RewardDto reward) {
        reward.setId(nextId++);
        rewards.add(reward);
        return ResponseEntity.status(HttpStatus.CREATED).body(reward);
    }
*/
  @PostMapping
  public ResponseEntity<RewardDto> createReward(@RequestBody RewardDto reward) {

      long start = System.currentTimeMillis();
      log.info("CREATE reward request received: userId={}, points={}, description={}",
              reward.getUserId(), reward.getPoints(), reward.getDescription());

      reward.setId(nextId++);
      rewards.add(reward);

      long timeTaken = System.currentTimeMillis() - start;
      log.info("CREATE reward success: id={}, totalRewards={}, timeTakenMs={}",
              reward.getId(), rewards.size(), timeTaken);

      return ResponseEntity.status(HttpStatus.CREATED).body(reward);
  }
/*
    // READ ALL - GET
    @GetMapping
    public ResponseEntity<List<RewardDto>> getAllRewards() {
        return ResponseEntity.ok(rewards);
    }
*/
@GetMapping
public ResponseEntity<List<RewardDto>> getAllRewards() {
    long start = System.currentTimeMillis();

    log.info("GET all rewards request received");

    long timeTaken = System.currentTimeMillis() - start;
    log.info("GET all rewards success: count={}, timeTakenMs={}", rewards.size(), timeTaken);

    return ResponseEntity.ok(rewards);
}
/*
    // READ ONE - GET by ID
    @GetMapping("/{id}")
    public ResponseEntity<RewardDto> getRewardById(@PathVariable Long id) {
        Optional<RewardDto> reward = rewards.stream().filter(r -> r.getId().equals(id)).findFirst();
        return reward.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }
*/
@GetMapping("/{id}")
public ResponseEntity<RewardDto> getRewardById(@PathVariable Long id) {
    long start = System.currentTimeMillis();
    log.info("GET reward by id request received: id={}", id);

    Optional<RewardDto> reward = rewards.stream().filter(r -> r.getId().equals(id)).findFirst();

    long timeTaken = System.currentTimeMillis() - start;

    if (reward.isPresent()) {
        log.info("GET reward by id success: id={}, timeTakenMs={}", id, timeTaken);
        return ResponseEntity.ok(reward.get());
    } else {
        log.warn("GET reward by id NOT FOUND: id={}, timeTakenMs={}", id, timeTaken);
        return ResponseEntity.notFound().build();
    }
}
/*
    // UPDATE - PUT
    @PutMapping("/{id}")
    public ResponseEntity<RewardDto> updateReward(@PathVariable Long id, @RequestBody RewardDto rewardDetails) {
        Optional<RewardDto> reward = rewards.stream().filter(r -> r.getId().equals(id)).findFirst();
        if (reward.isPresent()) {
            RewardDto existing = reward.get();
            existing.setUserId(rewardDetails.getUserId());
            existing.setPoints(rewardDetails.getPoints());
            existing.setDescription(rewardDetails.getDescription());
            return ResponseEntity.ok(existing);
        }
        return ResponseEntity.notFound().build();
    }
*/
@PutMapping("/{id}")
public ResponseEntity<RewardDto> updateReward(@PathVariable Long id, @RequestBody RewardDto rewardDetails) {
    long start = System.currentTimeMillis();
    log.info("UPDATE reward request received: id={}, userId={}, points={}, description={}",
            id, rewardDetails.getUserId(), rewardDetails.getPoints(), rewardDetails.getDescription());

    Optional<RewardDto> reward = rewards.stream().filter(r -> r.getId().equals(id)).findFirst();

    long timeTaken = System.currentTimeMillis() - start;

    if (reward.isPresent()) {
        RewardDto existing = reward.get();
        existing.setUserId(rewardDetails.getUserId());
        existing.setPoints(rewardDetails.getPoints());
        existing.setDescription(rewardDetails.getDescription());

        log.info("UPDATE reward success: id={}, timeTakenMs={}", id, timeTaken);
        return ResponseEntity.ok(existing);
    }

    log.warn("UPDATE reward NOT FOUND: id={}, timeTakenMs={}", id, timeTaken);
    return ResponseEntity.notFound().build();
}
/*
    // DELETE - DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteReward(@PathVariable Long id) {
        boolean removed = rewards.removeIf(r -> r.getId().equals(id));
        return removed ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }*/
@DeleteMapping("/{id}")
public ResponseEntity<Void> deleteReward(@PathVariable Long id) {
    long start = System.currentTimeMillis();
    log.info("DELETE reward request received: id={}", id);

    boolean removed = rewards.removeIf(r -> r.getId().equals(id));

    long timeTaken = System.currentTimeMillis() - start;

    if (removed) {
        log.info("DELETE reward success: id={}, timeTakenMs={}", id, timeTaken);
        return ResponseEntity.noContent().build();
    } else {
        log.warn("DELETE reward NOT FOUND: id={}, timeTakenMs={}", id, timeTaken);
        return ResponseEntity.notFound().build();
    }
}

}
