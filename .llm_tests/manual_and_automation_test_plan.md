**Test Plan for Migrated Java Project**

**Unit Test Inventory**

1. `ProjectApplication`:
	* `main` method: assert `SpringApplication.run` is called with correct arguments.
2. `AttendanceController`:
	* `buildSummary` method: assert correct string formatting.
	* `sendAttendanceEmailHtml` method: assert correct email service usage.
3. `AttendanceCronPM`:
	* `sendDailyEmail` method: assert correct attendance controller usage.

**Automated Test Plan**

1. Integration tests:
	* Test SOAP client usage with `SoapClient` class.
	* Test email service usage with `EmailService` class.
	* Test weekly attendance report service usage with `WeeklyAttendanceReportService` class.
2. API checks:
	* Test attendance API endpoints (e.g., `/api/attendance`).
	* Test SOAP API endpoints (e.g., `/soap/attendance`).
3. Regression suite:
	* Test attendance controller methods (e.g., `sendAttendanceEmailHtml`).
	* Test attendance cron job execution.

**Manual Test Cases**

1. User flow: Attendance report generation
	* Steps:
		1. Log in to the application.
		2. Navigate to attendance report page.
		3. Select date range.
		4. Click "Generate Report".
	* Expected result: Attendance report is generated and displayed.
2. User flow: Daily attendance email
	* Steps:
		1. Log in to the application.
		2. Navigate to attendance report page.
		3. Click "Send Daily Email".
	* Expected result: Daily attendance email is sent.

**Version-Migration Focus**

1. Dependency version changes:
	* Test compatibility with new dependency versions.
2. Runtime version changes:
	* Test compatibility with new runtime versions (e.g., Java 17).
3. SOAP client changes:
	* Test SOAP client usage with new SOAP API endpoints.
4. Email service changes:
	* Test email service usage with new email service configuration.
5. Weekly attendance report service changes:
	* Test weekly attendance report service usage with new report generation logic.