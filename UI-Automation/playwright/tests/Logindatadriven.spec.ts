
import { test, expect } from '@playwright/test';

// Test data for different user roles
const users = [
    { role: 'FD', username: 'iamfd', url: /frontdesk\/dashboard/ },
    { role: 'SUP', username: 'iamsup', url: /supervisor\/dashboard/ },
    { role: 'ENG', username: 'iameng', url: /engineer\/dashboard/ },
    { role: 'QC', username: 'iamqc', url: /qc\/dashboard/ }
];

// Data-driven login tests
for (const user of users) {

    test(`Verify ${user.role} is able to login`, async ({ page }) => {

        // Navigate to login page
       await page.goto('http://phoenix.techwithjatin.com/sign-in');
       await page.getByRole('textbox', { name: 'Username' }).clear();
       // Enter username
        await page.getByRole('textbox', { name: 'Username' })
            .fill(user.username);

        // Enter password
        await page.getByRole('textbox', { name: 'Password' })
            .fill('password');

        // Click Sign in
        await page.getByRole('button', { name: 'Sign in' }).click();

        // Verify role-specific dashboard URL
        await expect(page).toHaveURL(user.url);

    })

}
