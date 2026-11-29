# SPRINT_AI_1.1.0_Ollama
This is AI assistant for MCP client and server with Ollama LLM by using model qwen2.5:1.5b. It call the question from user to LLM, then LLM call MCP tools to connect business system
This is behaving streaming response to the user.

we use below version

SprintBoot: 3.5.1
SprintAI: 1.1.0
java: 17

It will show events similar to:
data: The

data: The refund

data: The refund for

data: The refund for transaction

data: The refund for transaction ID

data: The refund for transaction ID 1234

You have two choices:
- Browser: Single continuously updating response area (your current implementation).
- Postman: Real-time SSE events, displayed separately.

Example:
Spring AI Chat

  Copy query
Expected AI response

The refund for transaction ID 1234 is currently "Refund Initiated"
Illustrative response, not a live MCP request.
Result: The user can enter any query, and the browser updates the same response area as new AI output arrives. Your existing MCP Streamable HTTP integration remains unchanged.