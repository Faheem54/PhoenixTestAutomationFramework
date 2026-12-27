
import { test, expect } from '@playwright/test';

test('Navigate to Phoenix website', async ({ page }) => {

    // Open Phoenix application
    await page.goto('http://phoenix.techwithjatin.com/');

    // Verify the page URL
    await expect(page).toHaveURL(/phoenix\.techwithjatin\.com/);

    // Print page title
    console.log('Page Title:', await page.title());

});
