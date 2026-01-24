package io.reflectoring.com.company.backend;

//RewardDto is used for data object that represents a reward
public class RewardDto {
    private Long id;
    private String userId;
    private int points;
    private String description;

    public RewardDto() {}

    public RewardDto(Long id, String userId, int points, String description) {
        this.id = id;
        this.userId = userId;
        this.points = points;
        this.description = description;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public int getPoints() { return points; }
    public void setPoints(int points) { this.points = points; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
