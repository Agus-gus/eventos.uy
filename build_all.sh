set -e  # Detiene la ejecución si algún comando falla

echo "🏗️ Construyendo lab1..."
pushd lab1 > /dev/null
mvn clean package -DskipTests
popd > /dev/null

echo "🏗️ Construyendo lab2/eventos-uy..."
pushd lab2/eventos-uy > /dev/null
mvn clean package
popd > /dev/null

echo "🏗️ Construyendo lab3..."
pushd lab3 > /dev/null
mvn clean package
popd > /dev/null

echo "✅ Todos los proyectos se construyeron correctamente!"