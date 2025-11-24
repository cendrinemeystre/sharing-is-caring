#!/bin/bash

replaceWith=$1
tempDir=inFile.txt
temp=dirs.txt

grep -ril --exclude-dir=node_modules --exclude-dir=.git --exclude-dir=.idea --exclude=rename.sh example . > $tempDir
if [ -e "$tempDir" ]; then
  # rename all "example" in the Files
  while IFS= read -r line; do
       sed -i "s/example/${replaceWith}/g" $line
  done < "$tempDir"

  find . -type d -not -path "./example-client/node_modules/**" -name "*example*" > $temp
  tac $temp > switch.txt
  mv switch.txt $temp

 # rename all folders with "example"
  while IFS= read -r line; do
      if [[ "$line" == *example* ]]; then
        directory=$(dirname "$line")
        filename=$(basename "$line")
        newName=$(echo $filename | sed "s/example/${replaceWith}/")
        t="$directory/$newName"
        mv "$line" "$t"
      fi
  done < "$temp"
else
  echo "File not found: $tempDir"
  exit 0
fi

rm $tempDir
rm $temp