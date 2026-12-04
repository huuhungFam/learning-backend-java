# Java Backend with Security

Learn Java Backend first. Add Application Security and IAM step by step. Learn Cloud later, including while working.

**One backend route:** Java 21 → Spring Boot → Spring Data JPA/Hibernate → PostgreSQL.

Tiếng Việt: đây là lộ trình đang dùng trên branch `codex/java-backend-security-iam-cloud-roadmap`. Bộ 30 ngày cũ vẫn được giữ nguyên để tra cứu, không học hai lịch cùng lúc.

## Start here

1. Read the [roadmap](ROADMAP.md) once. It shows the stages and exit evidence.
2. Read [tools and setup](_support/TOOLS.md), only the first-stage section. Do not install every tool now.
   Read the short [study guide](STUDY_GUIDE.md) once; lessons no longer repeat those rules.
3. Open [S01-L01](lessons/S01-L01.md) and its [answer TXT](answers/S01-L01.txt). Try the pending baseline before looking at a worked example.
4. Use one **60–90 minute meeting** at a time. A lesson can take several meetings. Stop at the next unfinished step.
5. Submit any completed part when you want a review. Ask to save a checkpoint only when you want the state/log updated.

Three months is a review point, not a completion deadline. Start with about 4–5 meetings a week if comfortable and reduce the load when needed. The 109 units include later Security/IAM/Cloud; they are not expected to fit into three months. Backend job evidence is assessed after S08; later cloud is not required before applying.

## A small meeting

Use roughly 5–10 minutes to recall earlier work, 10–20 minutes for one explanation, 25–40 minutes for one small task, and 10–20 minutes for checking, English and a next-step note. Choose a total within 60–90 minutes. If setup consumes the meeting, record that and continue later; do not add hidden extra hours.

Tasks use simple English. New words have Vietnamese meanings. Ask for a short Vietnamese explanation when the mechanism is unclear. Technical answers can be in either language; English corrections do not reduce the technical assessment.

## What to open each time

- The current lesson and its `answers/SNN-LNN.txt`.
- The separate review `answers/SNN-LNN-review.md` if one exists.
- [STATE](_support/STATE.md) when resuming with another AI; it starts with no assessed skill level.

Code and SQL go in [agreed practice files](_support/PROJECT.md), not only in the TXT. The two existing backend projects remain reference material. This documentation task did not authorize future source/DB/configuration changes, public deployment or job applications.

## Use any AI

An AI with this repo reads [PROMPT.md](PROMPT.md), the state and only the current lesson/submission and needed dependencies. It must distinguish reading, static review and actual execution.

For an AI without repo access, export a text package from the repo root using Python 3.9 or newer:

```powershell
python learning-path/_support/tools/export_handoff.py --lesson S01-L01
```

This creates `answers/S01-L01-handoff.txt`. It includes the prompt, study guide, baseline rules, state, current lesson/TXT, review criteria, relevant scenario, current/nearest earlier reviews and explicit upstream submissions. Re-export after changing answers or code. Add agreed code/output files with repeated `--include practice/java-backend/...` arguments. The exporter reports missing/oversized files and does not run code, grade work, change progress or fetch websites. Check the included file list and remove secrets before sharing; filtering filenames is not a secret detector.

Without Python, send the prompt, state, current lesson/TXT, review and relevant code/output directly. A path on your computer does not give another AI the file content.

## Course files

| File or folder | Use |
| --- | --- |
| [ROADMAP](ROADMAP.md) | Stages and priorities |
| [stages/S01](stages/S01.md) onward | Stage entry/exit and lesson list |
| `lessons/` and [answers](answers/README.md) | Tasks and your work |
| [PROMPT](PROMPT.md) | Shared tutor/reviewer instructions |
| [STUDY_GUIDE](STUDY_GUIDE.md) | Pace, evidence, English and how to use a lesson |
| [_support/CONTRACTS](_support/CONTRACTS.md) | Concrete input/API/error/gate requirements |
| [_support/COVERAGE](_support/COVERAGE.md) | Topic → lesson evidence map |
| [_support/RESOURCES](_support/RESOURCES.md) | Official reading and version notes |
| [_support/REFERENCE_MAP](_support/REFERENCE_MAP.md) | Small local source references and staged app setup |
| [_support/GRADING_GUIDE](_support/GRADING_GUIDE.md) | Review and gate rules |

To check course links, lesson/answer IDs and prerequisite consistency after a later documentation edit, run `python learning-path/_support/tools/check_course.py` from the repo root. This checks documentation structure; it does not grade the learner or run backend labs.

[Old course](../learning-speedrun/month-01/README.md) · [JPA reference](../01-springboot-jpa/documents/00_READ_ME_FIRST.md)
