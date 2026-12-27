import fs from 'fs';

function getJsonData(filePath: string): any {
    const data = fs.readFileSync(filePath, 'utf-8');
    const jsonData=JSON.parse(data);
    return jsonData;
}