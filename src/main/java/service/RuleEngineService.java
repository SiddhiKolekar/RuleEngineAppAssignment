package service;

import model.Transaction;
import org.springframework.stereotype.Service;
import store.RuleStore;

import javax.script.Bindings;
import javax.script.ScriptEngine;
import javax.script.ScriptEngineManager;
import java.util.ArrayList;
import java.util.List;
@Service
public class RuleEngineService {
    private final RuleStore ruleStore;
    private final ScriptEngine engine;

    public RuleEngineService(RuleStore ruleStore) {
        this.ruleStore = ruleStore;
        this.engine = new ScriptEngineManager().getEngineByName("JavaScript");
    }

    public List<Transaction> evaluate(List<Transaction> transactions) {
        List<Transaction> matched = new ArrayList<>();

        for (Transaction tx : transactions) {
            for (String rule : ruleStore.getRules()) {
                if (matches(tx, rule)) {
                    matched.add(tx);
                    break;
                }
            }
        }
        return matched;
    }

    private boolean matches(Transaction tx, String rule) {
        try {
            Bindings bindings = engine.createBindings();
            bindings.put("amount", tx.getAmount());
            bindings.put("type", tx.getType());
            bindings.put("category", tx.getCategory());

            return Boolean.TRUE.equals(engine.eval(rule, bindings));
        } catch (Exception e) {
            return false;
        }
    }
}