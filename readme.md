## /api/jobs

JOB entity : 
    id(Long), name(string), description(string), status(string), once(boolean), cronExpression(String), runAt(date), 
    command(String) 

1. Create a JOB
    POST /api/jobs/ @RequestBody JobDTO

2. Delete a JOB 
    DELETE /api/jobs/{jobId} @PathVariable jobId

3. Update a JOB 
    PUT /api/jobs/{jobId} @PathVariable jobId, @RequestBody jobDTO

4. Get the JOB
    GET /api/jobs --> Return all the jobs stored in the DB
    GET /api/jobs?jobId=1 @PathVariable get the job for the jobId.
    GET /api/jobs?userId=2 @PathVariable userId get the job for the userId