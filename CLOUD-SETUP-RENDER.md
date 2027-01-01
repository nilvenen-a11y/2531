# AutoProof cloud connection (Render)

This project uses the official AvtoVinCod REST API through the AutoProof backend.
The AvtoVinCod login website is not the API host; the API host is `https://api.avtovincod.ru`.
The AvtoVinCod Bearer token must stay on the backend and must never be embedded in the APK.

## One-time deployment

1. Push this archive's contents to the GitHub repository (keep `render.yaml` at the repository root).
2. In Render, choose **New → Blueprint**, connect the GitHub repository and deploy the `render.yaml` Blueprint.
3. When prompted, enter your AvtoVinCod API token as the secret value for `AVC_TOKEN`.
   Get the token in the AvtoVinCod account area. Do not paste it into source files or commit it to GitHub.
4. Render creates `https://autoproof-proofv4-api.onrender.com`, deploys the Docker backend, mounts persistent storage for the opt-in contact database, and checks `/health`.
5. The Android app is configured to use that HTTPS address by default. GitHub Actions can override it with the repository variable `AUTOPROOF_API_BASE_URL` if the Render service name/URL differs.

After the first deployment, Render automatically redeploys when the connected GitHub branch changes. The app calls the cloud backend automatically when a user runs a check; no phone-local server or manual Python start is needed.

## Important

- Render's paid Starter service is specified because the backend needs an always-on service and persistent disk. Hosting charges are separate from AvtoVinCod API request charges.
- The API token and optional messaging-provider secrets must be set in Render's environment settings, not in this repository.
- The `/` page returns AutoProof service status; `/health` is the machine health check.
- The service being online does not guarantee AvtoVinCod has accepted the token or has balance. Check `/health` for `avtovincod_configured`, then test a real provider request.
- Release APK signing is still a separate Google Play/distribution requirement.
