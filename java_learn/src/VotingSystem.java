import java.util.HashMap;
import java.util.Map;

interface Voteable {
    void vote(String candidateName);
    int getVotes(String candidateName);
    Map<String, Integer> getAllVotes();
    void addCandidate(String name);
}

class Candidate {
    private String name;
    private int votes;

    public Candidate(String name) {
        this.name = name;
        this.votes = 0;
    }

    public String getName() {
        return name;
    }

    public int getVotes() {
        return votes;
    }

    public void addVote() {
        this.votes++;
    }
}

class SimpleVotingSystem implements Voteable {
    private Map<String, Candidate> candidates;
    private String title;

    public SimpleVotingSystem(String title) {
        this.title = title;
        this.candidates = new HashMap<>();
    }

    @Override
    public void addCandidate(String name) {
        if (!candidates.containsKey(name)) {
            candidates.put(name, new Candidate(name));
            System.out.println("✅ 添加候选人：" + name);
        } else {
            System.out.println("❌ 候选人 " + name + " 已存在");
        }
    }

    @Override
    public void vote(String candidateName) {
        Candidate candidate = candidates.get(candidateName);
        if (candidate != null) {
            candidate.addVote();
            System.out.println("🗳️  成功投票给：" + candidateName);
        } else {
            System.out.println("❌ 候选人 " + candidateName + " 不存在");
        }
    }

    @Override
    public int getVotes(String candidateName) {
        Candidate candidate = candidates.get(candidateName);
        if (candidate != null) {
            return candidate.getVotes();
        }
        return 0;
    }

    @Override
    public Map<String, Integer> getAllVotes() {
        Map<String, Integer> result = new HashMap<>();
        for (Candidate candidate : candidates.values()) {
            result.put(candidate.getName(), candidate.getVotes());
        }
        return result;
    }

    public void printResult() {
        System.out.println("\n========== " + title + " ==========");
        System.out.println("📊 投票结果统计：");
        System.out.println("----------------------------------------");
        
        String winner = "";
        int maxVotes = -1;
        int totalVotes = 0;
        
        for (Candidate candidate : candidates.values()) {
            int votes = candidate.getVotes();
            totalVotes += votes;
            System.out.println("   " + candidate.getName() + "：" + votes + " 票");
            
            if (votes > maxVotes) {
                maxVotes = votes;
                winner = candidate.getName();
            }
        }
        
        System.out.println("----------------------------------------");
        System.out.println("📈 总投票数：" + totalVotes);
        System.out.println("🏆 当前领先：" + winner + "（" + maxVotes + " 票）");
    }
}

public class VotingSystem {
    public static void main(String[] args) {
        System.out.println("🎯 欢迎使用在线投票系统\n");
        
        Voteable votingSystem = new SimpleVotingSystem("最佳程序员评选");
        
        System.out.println("=== 添加候选人 ===");
        votingSystem.addCandidate("张三");
        votingSystem.addCandidate("李四");
        votingSystem.addCandidate("王五");
        votingSystem.addCandidate("张三");
        
        System.out.println("\n=== 开始投票 ===");
        votingSystem.vote("张三");
        votingSystem.vote("张三");
        votingSystem.vote("李四");
        votingSystem.vote("王五");
        votingSystem.vote("李四");
        votingSystem.vote("张三");
        votingSystem.vote("赵六");
        
        ((SimpleVotingSystem) votingSystem).printResult();
        
        System.out.println("\n💡 系统说明：");
        System.out.println("   Voteable 是投票系统的接口");
        System.out.println("   SimpleVotingSystem 是实现类");
        System.out.println("   你可以替换不同的实现类，而不改变使用方式");
    }
}
