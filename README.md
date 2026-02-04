# 🏥 Patient Search API

> AI-Generated from JIRA Ticket SCRUM-5 using GitHub Copilot
# Jira to Deployment Demo

## Setup

1. Install required dependencies:
   ```
   pip install requests python-dotenv
   ```

2. Configure your Jira credentials:
   - Copy `.env.example` to `.env`
   - Update with your Jira URL, email, and API token
   - To generate an API token: https://id.atlassian.com/manage-profile/security/api-tokens

3. Run the script:
   ```
   python fetch_jira_ticket.py
   ```

## Environment Variables

- `JIRA_URL`: Your Jira instance URL (e.g., https://yourcompany.atlassian.net)
- `JIRA_EMAIL`: Your Jira account email
- `JIRA_API_TOKEN`: Your Jira API token
