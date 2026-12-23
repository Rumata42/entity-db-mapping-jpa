# entity-db-mapping-jpa

A dataset of 24 tasks for database migrations of a JPA model: 17 migration tasks and 7 control tasks.
One repository holds all tasks. `scripts/dataset.py` assembles each task as a separate project from layers.

| Path | Content |
| --- | --- |
| `layers/common` | The application without a migration tool |
| `layers/model`, `layers/large` | The two entity models. `scripts/large_model.py` generates the large one |
| `layers/released`, `layers/large-released` | The released schema and sample rows |
| `cases/<id>` | `TASK.md` for the agent, `case.json`, the overlay, the reference solution, and probes |
| `verification` | The verifier. The agent never gets it |
| `benchmark/tasks.md` | The task list for maintainers |

## Commands

Set `JAVA_HOME` to JDK 21. Maven must have the dependencies in its local repository.

```sh
python3 scripts/dataset.py build 06             # assemble build/cases/<id>/project with its database
python3 scripts/dataset.py verify 06 <project>  # verify a solved copy of the project
python3 scripts/dataset.py check                # references pass, untouched projects and probes fail
python3 scripts/dataset.py export 06 out.tgz    # the archive for the agent
python3 scripts/dataset.py large                # regenerate the large model
```

`verify` reports `roundTrip` and `schemaDifferenceCount`. `reward` is 1 when both are clean and the files are in the right place.

## Generator run

`python3 scripts/generator_run.py prepare` assembles `build/generator`: one Maven project with a module and a data source for each migration task, and `PROMPT.md` for the agent in the IDE.
`python3 scripts/generator_run.py verify` verifies the outputs in `build/generator/out`. Run `dataset.py check` before both commands.
