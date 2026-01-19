package controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.tags.Tag;
import model.RuleRequest;
import model.Transaction;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import service.RuleEngineService;
import store.RuleStore;

import java.util.List;

@RestController
@RequestMapping("/api")
@Tag(name = "Rule Engine API")
public class RuleController {
    private final RuleStore ruleStore;
    private final RuleEngineService ruleEngineService;

    public RuleController(RuleStore ruleStore, RuleEngineService ruleEngineService) {
        this.ruleStore = ruleStore;
        this.ruleEngineService = ruleEngineService;
    }

    @PostMapping("/rules")
    @Operation(summary = "Add dynamic rules")
    public String addRules(@RequestBody RuleRequest request) {
        ruleStore.addRules(request.getRules());
        return "Rules added successfully";
    }

    @GetMapping("/rules")
    @Operation(summary = "Get active rules")
    public List<String> getRules() {
        return ruleStore.getRules();
    }

    @PostMapping("/evaluate")
    @Operation(summary = "Evaluate transactions against rules")
    public List<Transaction> evaluate(@RequestBody List<Transaction> transactions) {
        return ruleEngineService.evaluate(transactions);
    }
}
