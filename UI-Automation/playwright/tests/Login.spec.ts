import{test,expect}from'@playwright/test';
test('verify if FD is able to Login into the site',async({page})=>{
await page.goto('http://phoenix.techwithjatin.com/');
await page.getByRole('textbox',{name:'Username'}).clear();
 await page.getByRole('textbox',{name:'Username'}).fill('iamfd');
 await page.getByRole('textbox',{name:'Password'}).fill('password');
 await page.getByRole('button',{name:'Sign in'}).click();
await expect(page).toHaveURL(/frontdesk\/dashboard/); 






})