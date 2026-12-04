# Review guide

Version: `jpa-security-1`. Each lesson's **Check your work**, its Q1/LAB1 and referenced [baseline contracts](CONTRACTS.md) define the topic-specific requirements. Explicit learner variants are read alongside them. EN1 is reviewed separately. This guide defines shared evidence rules, not hidden extra questions.

## Per submitted ID

Use one finding: **correct**, **partly correct**, **needs revision**, **not submitted**, or **insufficient evidence**. Say which claim is supported, what is missing/wrong and one small next task. Do not assign arbitrary percentage/skill scores. An empty TXT is not a completed attempt and not a failed answer.

Q1 needs correct reasoning, a concrete example and a limit/failure case. The initial baseline uses the three explicit prediction questions instead; do not reveal answers before the first attempt. LAB1 needs the requested artifact and checks. A design/analysis task can be complete without execution when the lesson asks for a design, but must be labeled as such. An implementation task needs the relevant source/query/diff and actual output to establish execution.

Accept equivalent correct implementations and phrasing. If contract ambiguity materially changes the result, resolve it before concluding and record the agreed interpretation. If criteria change after practice, freeze a new variant ID such as `S05-L12-V01`; keep the old attempt and do not retroactively change its rubric.

## Evidence and independence

- Distinguish static review, learner-provided run output and an AI's actual run. Include command, working directory, versions and short relevant output; never invent build/CI/API/DB success.
- A useful test fails if the important rule is removed. Check observable behavior and important boundaries; test counts alone are not evidence of depth.
- H2 validates only the checks actually run there. PostgreSQL optimizer/isolation/locking checks need PostgreSQL evidence, a controlled concurrent schedule and actual values.
- Keep source/configuration/reference assumptions explicit. Never take copied reference code as proof of learner authorship.
- Record syntax lookup, conceptual hints, logic hints and AI-written portions separately. Provided logic is assisted practice; independence needs a new equivalent task after a delay.
- Protect the original TXT/code/SQL. Append review rounds in `answers/SNN-LNN-review.md`. Do not write a filled solution into the submission while grading.

## Stage gates

Each stage's last lesson supplies its gate task and specific checks. The default task is ready for self-study. Before an assessment variant, record its changes, baseline commit or file snapshot if relevant, allowed tools/help and expected artifacts. Gate work can span meetings and has no compulsory six-hour timer. Without an available reviewer, practice is recorded but independent/delayed verification remains pending.

Review these dimensions separately: mechanism/explanation, bounded implementation or design, success/failure and boundary checks, evidence quality, and ability to adapt independently. EN1 has a separate language note. The gate is complete only when its core topic checks are met and a later small comparable task is independently explained/checked. Record **provisional / pending delayed check** when appropriate; do not make the learner redo demonstrated parts merely because a different day starts.

Serious authorization bypass, secret exposure, corrupt money/stock rules or missing essential Java/SQL/JPA/test evidence blocks the affected gate's completion. Report the concrete failure and a bounded repair task. Other strong areas do not offset that gap. A single gate does not justify a global framework proficiency rating.

S08 readiness is limited to demonstrated small Java Backend tasks and matching role requirements. Later AppSec/IAM/Cloud are separate growth evidence, not prerequisites for every backend application. S11 design review must never be reported as a successful deployment without actual deployment evidence. No gate guarantees employment.

## Review record

Record: lesson/version/variant; submitted IDs; evidence and actual/static status; per-ID finding and reason; help used; unresolved criteria; bounded next task; English suggestions; delayed check when due. Update [STATE](STATE.md) and append [SESSION_LOG](SESSION_LOG.md) only when asked to save progress.
