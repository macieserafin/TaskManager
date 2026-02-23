package macieserafin.pjwstk.edu.pl.task;

public class Task {
    private String name;
    private String description;
    private int priority;
    private Boolean done;

    private Task(Builder builder) {
        this.name = builder.name;
        this.description = builder.description;
        this.priority = builder.priority;
        this.done = builder.done;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getPriority() {
        return priority;
    }

    public Boolean isDone() {
        return done;
    }

    public String getName() {
        return name;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private String name;
        private String description = "";
        private int priority = 0;
        private boolean done = false;

        public Builder name(String name) {
            this.name = name;
            return this;
        }
        public Builder description(String description) {
            this.description = description;
            return this;
        }
        public Builder priority(int priority) {
            this.priority = priority;
            return this;
        }
        public Builder complete(boolean done) {
            this.done = done;
            return this;
        }

        public Task build() {
            if (name == null || priority < 0 || priority > 5) {
                throw new IllegalArgumentException("Niepoprawne dane Taska");
            }
            return new Task(this);
        }
    }

    @Override
    public String toString() {
        return "Task [name=" + name + ", description=" + description + ", priority=" + priority + "]";
    }
}
