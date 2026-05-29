# Working Notes

## Development Rules

- Build one module or vertical feature slice at a time.
- For each module, complete API, service, repository, tests, docs, and basic manual verification before marking it done.
- Commit after each completed module or meaningful milestone.
- Push to Git after each completed module or meaningful milestone once the remote is configured.
- Keep comments useful and explain non-obvious business or infrastructure decisions.
- Prefer free local tools for practice. Use cloud services only when a free tier is acceptable and documented.

## Git Reminder

Before starting a module:

```bash
git status
```

After completing and testing a module:

```bash
git add .
git commit -m "Complete <module-name> skeleton"
git push
```

If no remote exists yet, create the repository first and add `origin`.

