payload:
{
"channelType": "EMAIL",
"templateType": "CRITICAL",
"data": {
"subject": "EOD Report",
"body": "PFB eod report with attachment. let me know if you have any concern",
"recipient": "himanshu3198live@gmail.com",
"headers": ["Service", "Status", "Latency (ms)"],
"rows": [
["Auth", "UP", "120"],
["Database", "UP", "350"],
["Notification", "DELAYED", "890"]
],
"attachmentPath": "C:/Users/himan/IdeaProjects/notificationservice/src/main/resources/dummy.txt"
}
}
