//https://leetcode.com/problems/design-twitter/description/

import java.util.*;

public class twitter {

    private static int timestamp = 0; // global timer

    // Tweet class to store id and time
    private static class Tweet {
        int id;
        int time;

        Tweet(int id, int time) {
            this.id = id;
            this.time = time;
        }
    }

    // User → tweets
    private HashMap<Integer, List<Tweet>> tweets;
    // User → followees
    private HashMap<Integer, Set<Integer>> follows;

    public twitter() {
        tweets = new HashMap<>();
        follows = new HashMap<>();
    }

    // postTweet
    public void postTweet(int userId, int tweetId) {
        if (!tweets.containsKey(userId)) {
            tweets.put(userId, new ArrayList<>());
        }
        tweets.get(userId).add(new Tweet(tweetId, timestamp++));
    }

    // getNewsFeed
    public List<Integer> getNewsFeed(int userId) {
        PriorityQueue<Tweet> maxHeap = new PriorityQueue<>(
                (a, b) -> b.time - a.time
        );

        // include user's own tweets
        if (tweets.containsKey(userId)) {
            List<Tweet> tlist = tweets.get(userId);
            for (int i = 0; i < tlist.size(); i++) {
                maxHeap.offer(tlist.get(i));
            }
        }

        // include followees' tweets
        if (follows.containsKey(userId)) {
            Set<Integer> fset = follows.get(userId);
            Iterator<Integer> it = fset.iterator();
            while (it.hasNext()) {
                int followee = it.next();
                if (tweets.containsKey(followee)) {
                    List<Tweet> tlist = tweets.get(followee);
                    for (int i = 0; i < tlist.size(); i++) {
                        maxHeap.offer(tlist.get(i));
                    }
                }
            }
        }

        // collect top 10
        List<Integer> feed = new ArrayList<>();
        int count = 0;
        while (!maxHeap.isEmpty() && count < 10) {
            feed.add(maxHeap.poll().id);
            count++;
        }
        return feed;
    }

    // follow
    public void follow(int followerId, int followeeId) {
        if (!follows.containsKey(followerId)) {
            follows.put(followerId, new HashSet<>());
        }
        follows.get(followerId).add(followeeId);
    }

    // unfollow
    public void unfollow(int followerId, int followeeId) {
        if (follows.containsKey(followerId)) {
            follows.get(followerId).remove(followeeId);
        }
    }
}
