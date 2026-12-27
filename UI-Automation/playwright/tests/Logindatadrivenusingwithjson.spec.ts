
import { test, expect } from '@playwright/test';
import users from '../../src/data/users.json';

// Test data for different user roles

// Data-driven login tests
for (const user of users) {

    test(`Verify ${user.role} is able to login`, async ({ page }) => {

        // Navigate to login page
await page.goto('http://phoenix.techwithjatin.com/sign-in', {
    waitUntil: 'domcontentloaded'
});       await page.getByRole('textbox', { name: 'Username' }).clear();
       // Enter username
        await page.getByRole('textbox', { name: 'Username' })
            .fill(user.Username);

        // Enter password
        await page.getByRole('textbox', { name: 'Password' })
            .fill('password');

        // Click Sign in
        await page.getByRole('button', { name: 'Sign in' }).click();

        // Verify role-specific dashboard URL
const expectedPath = user.url.replace(/\/+$/, '');

await expect(page).toHaveURL(
    new RegExp(`${expectedPath}/?$`)
);
    })

}
