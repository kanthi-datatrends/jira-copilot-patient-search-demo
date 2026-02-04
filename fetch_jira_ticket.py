import requests
from requests.auth import HTTPBasicAuth
import json
import os
from dotenv import load_dotenv

# Load environment variables from .env file
load_dotenv()

def fetch_jira_ticket(ticket_id):
    """
    Fetch Jira ticket details using Jira REST API
    """
    # Jira configuration - set these as environment variables or update directly
    jira_url = os.getenv('JIRA_URL', 'https://your-domain.atlassian.net')
    jira_email = os.getenv('JIRA_EMAIL', 'your-email@example.com')
    jira_api_token = os.getenv('JIRA_API_TOKEN', 'your-api-token')
    
    # API endpoint
    endpoint = f"{jira_url}/rest/api/3/issue/{ticket_id}"
    
    # Make the request
    try:
        response = requests.get(
            endpoint,
            auth=HTTPBasicAuth(jira_email, jira_api_token),
            headers={"Accept": "application/json"}
        )
        
        if response.status_code == 200:
            issue = response.json()
            
            # Extract key information
            print(f"\n{'='*60}")
            print(f"Ticket: {issue['key']}")
            print(f"{'='*60}")
            print(f"Summary: {issue['fields']['summary']}")
            print(f"Status: {issue['fields']['status']['name']}")
            print(f"Type: {issue['fields']['issuetype']['name']}")
            print(f"Priority: {issue['fields']['priority']['name'] if issue['fields'].get('priority') else 'None'}")
            print(f"Assignee: {issue['fields']['assignee']['displayName'] if issue['fields'].get('assignee') else 'Unassigned'}")
            print(f"Reporter: {issue['fields']['reporter']['displayName']}")
            print(f"Created: {issue['fields']['created']}")
            print(f"Updated: {issue['fields']['updated']}")
            
            if issue['fields'].get('description'):
                print(f"\nDescription:")
                print(f"{issue['fields']['description']}")
            
            print(f"\n{'='*60}\n")
            
            # Save to JSON file
            with open(f'{ticket_id}.json', 'w') as f:
                json.dump(issue, f, indent=2)
            print(f"Full details saved to {ticket_id}.json")
            
            return issue
        else:
            print(f"Error: {response.status_code}")
            print(f"Message: {response.text}")
            return None
            
    except Exception as e:
        print(f"Error fetching ticket: {str(e)}")
        return None

if __name__ == "__main__":
    ticket_id = "SCRUM-5"
    fetch_jira_ticket(ticket_id)
