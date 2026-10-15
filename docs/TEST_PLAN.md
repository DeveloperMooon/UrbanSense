# Manual test plan

Run these checks after configuring MySQL and deploying to Tomcat.

1. Open `/UrbanSense/`; confirm it redirects to the complaint dashboard.
2. Submit a complaint with all fields filled; confirm it appears in the list.
3. Run `SELECT * FROM complaints;` in MySQL Workbench; confirm the record exists.
4. Change the record status to `In Progress`; confirm the dashboard and database show the update.
5. Try submitting a form with a required field empty; browser validation should block it.
6. Restart Tomcat and reload; previously saved complaints should remain.

Record the actual results in your own environment. Do not claim tests passed until you have run them.
