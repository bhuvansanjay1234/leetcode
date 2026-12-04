import java.util.*;

class Twitter {
    private static int timestamp = 0;

    // Maps userId -> set of followeeIds
    private Map<Integer, Set<Integer>> followingMap;
    // Maps userId -> head of their linked list of tweets (newest first)
    private Map<Integer, Tweet> tweetMap;

    // Inner class representing a Tweet node in a linked list
    private static class Tweet {
        int id;
        int time;
        Tweet next;

        public Tweet(int id, int time) {
            this.id = id;
            this.time = time;
            this.next = null;
        }
    }

    public Twitter() {
        followingMap = new HashMap<>();
        tweetMap = new HashMap<>();
    }

    public void postTweet(int userId, int tweetId) {
        Tweet newTweet = new Tweet(tweetId, timestamp++);
        // Prepend the new tweet to the user's tweet chain so the newest is always at the head
        newTweet.next = tweetMap.get(userId);
        tweetMap.put(userId, newTweet);
    }

    public List<Integer> getNewsFeed(int userId) {
        List<Integer> feed = new ArrayList<>();

        // Max-Heap ordered by tweet timestamp (newest first)
        PriorityQueue<Tweet> maxHeap = new PriorityQueue<>((a, b) -> b.time - a.time);

        // 1. Add the user's own most recent tweet (if any)
        if (tweetMap.containsKey(userId)) {
            maxHeap.offer(tweetMap.get(userId));
        }

        // 2. Add the most recent tweet of everyone the user follows
        Set<Integer> followees = followingMap.get(userId);
        if (followees != null) {
            for (int followeeId : followees) {
                if (tweetMap.containsKey(followeeId)) {
                    maxHeap.offer(tweetMap.get(followeeId));
                }
            }
        }

        // 3. Extract the top 10 most recent tweets
        while (!maxHeap.isEmpty() && feed.size() < 10) {
            Tweet newest = maxHeap.poll();
            feed.add(newest.id);

            // Push the next older tweet from the same author into the heap
            if (newest.next != null) {
                maxHeap.offer(newest.next);
            }
        }

        return feed;
    }

    public void follow(int followerId, int followeeId) {
        // Users shouldn't add themselves as a separate followee to avoid duplicate tweets in the feed
        if (followerId == followeeId) {
            return;
        }
        followingMap.putIfAbsent(followerId, new HashSet<>());
        followingMap.get(followerId).add(followeeId);
    }

    public void unfollow(int followerId, int followeeId) {
        if (followingMap.containsKey(followerId)) {
            followingMap.get(followerId).remove(followeeId);
        }
    }
}
